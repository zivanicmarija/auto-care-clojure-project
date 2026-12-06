(ns auto-care.vehicles)

(def vehicles
  [{:id 1
    :make "Volkswagen"
    :model "Golf"
    :year 2017
    :engine "1.6 TDI"}

   {:id 2
    :make "BMW"
    :model "3 Series"
    :year 2015
    :engine "2.0 Diesel"}

   {:id 3
    :make "Audi"
    :model "A3"
    :year 2019
    :engine "2.0 TDI"}])

(defn vehicle-by-id [vehicles vehicle-id]
  (first
    (filter (fn [vehicle]
              (= (:id vehicle) vehicle-id))
            vehicles)))

(defn vehicles-by-make [vehicles make]
  (filter (fn [vehicle]
            (= (:make vehicle) make))
          vehicles))

(defn vehicle-summary [vehicle]
  {:id (:id vehicle)
   :name (str (:make vehicle) " " (:model vehicle))
   :details (str (:year vehicle) " | " (:engine vehicle))})
