
(ns auto-care.vehicles-test
  (:require [clojure.test :refer :all]
            [auto-care.vehicles :as vehicles]))

(def test-vehicles
  [{:id 101
    :make "Toyota"
    :model "Corolla"
    :year 2020
    :engine "1.8 Hybrid"}

   {:id 102
    :make "BMW"
    :model "2 Series"
    :year 2017
    :engine "2.0 Diesel"}

   {:id 103
    :make "Audi"
    :model "A3"
    :year 2019
    :engine "2.0 TDI"}])


(deftest vehicle-by-id-test
  (testing "Finds a vehicle by ID"
    (is (= (first test-vehicles)
           (vehicles/vehicle-by-id test-vehicles 101))))
  (testing "Returns nil for an unknown ID"
    (is (nil? (vehicles/vehicle-by-id test-vehicles 99999999)))))

(deftest vehicles-by-make-test
  (testing "Returns vehicles from the selected make"
    (is (= [(second test-vehicles)]
           (vec (vehicles/vehicles-by-make test-vehicles "BMW")))))
  (testing "Returns an empty collection for an unknown make"
    (is (empty? (vehicles/vehicles-by-make test-vehicles "Mercedes")))))

(deftest vehicle-summary-test
  (testing "Creates a vehicle summary"
    (is (= {:id 101
            :name "Toyota Corolla"
            :details "2020 | 1.8 Hybrid"}
           (vehicles/vehicle-summary (first test-vehicles))))))
