(ns auto-care.vehicle-catalog
  (:require [clojure.java.io :as io]
            [cheshire.core :as json]
            [clojure.string :as str]))

(defn load-vehicle-make [make-id]
  (let [file (io/resource (str "data/vehicles/" make-id ".json"))]
    (if file
      (json/parse-string (slurp file) true)
      nil)))

(defn get-vehicle-makes []
  (->> (file-seq (io/file "resources/data/vehicles"))
       (filter #(.isFile %))
       (map #(.getName %))
       (filter #(.endsWith % ".json"))
       (map #(str/replace % ".json" ""))
       sort
       vec))

(defn get-vehicle-make-details []
  (map (fn [make]
         {:id make
          :name (:name (first (:makes (load-vehicle-make make))))})
       (get-vehicle-makes)))

(defn get-vehicle-models [make]
  (let [vehicle-data (load-vehicle-make make)
        models (:models (first (:makes vehicle-data)))]
    (map :name
         (filter #(seq (:generations %)) models))))

(defn get-vehicle-generations [make model]
  (let [vehicle-data (load-vehicle-make make)
        models (:models (first (:makes vehicle-data)))
        selected-model (first (filter (fn [vehicle-model]
                                        (= (:name vehicle-model) model))
                                      models))]
    (map (fn [generation]
           {:name (:name generation)
            :year-start (:yearStart generation)
            :year-end (:yearEnd generation)
            :engines (:engines generation)})
         (:generations selected-model))))

(defn get-vehicle-generations-by-year [make model year]
  (filter (fn [generation]
            (and (<= (:year-start generation) year)
                 (or (nil? (:year-end generation))
                     (>= (:year-end generation) year))))
          (get-vehicle-generations make model)))

(defn get-vehicle-years [make model]
  (->> (get-vehicle-generations make model)
       (mapcat (fn [generation]
                 (let [start (:year-start generation)
                       end (or (:year-end generation)
                               (.getValue (java.time.Year/now)))]
                   (range start (inc end)))))
       distinct
       sort
       vec))

(defn get-vehicle-engines [generation]
  (map (fn [engine]
         {:label (:label engine)
          :fuel-type (:fuelType engine)
          :power-hp (:powerHp engine)
          :transmission (:transmission engine)})
       (:engines generation)))