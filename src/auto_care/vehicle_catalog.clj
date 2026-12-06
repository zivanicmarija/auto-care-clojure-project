(ns auto-care.vehicle-catalog
  (:require [clojure.java.io :as io]
            [cheshire.core :as json]))

(defn load-vehicle-make [make-file]
  (let [file (io/resource (str "data/vehicles/" make-file ".json"))]
    (if file
      (json/parse-string (slurp file) true)
      nil)))

(defn get-vehicle-models [make]
  (let [vehicle-data (load-vehicle-make make)]
    (map :name
         (:models (first (:makes vehicle-data))))))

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
            :body-type (:bodyType generation)
            :engines (:engines generation)})
         (:generations selected-model))))

(defn get-vehicle-generations-by-year [make model year]
  (filter (fn [generation]
            (and (<= (:year-start generation) year)
                 (or (nil? (:year-end generation))
                     (>= (:year-end generation) year))))
          (get-vehicle-generations make model)))

(defn get-vehicle-engines [generation]
  (map (fn [engine]
         {:label (:label engine)
          :fuel-type (:fuelType engine)
          :power-hp (:powerHp engine)
          :transmission (:transmission engine)})
       (:engines generation)))