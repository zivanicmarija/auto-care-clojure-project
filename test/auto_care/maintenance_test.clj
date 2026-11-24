(ns auto-care.maintenance-test
  (:require [clojure.test :refer :all]
            [auto-care.maintenance :as maintenance]))

(def test-tasks
  [{:name "Oil change"
    :km-since-service 10000
    :interval 10000
    :action "Replace engine oil."
    :responsibility "Mechanic"}

   {:name "Tire inspection"
    :km-since-service 2000
    :interval 5000
    :action "Check tire pressure."
    :responsibility "User"}])


(deftest task-due-test
  (testing "A task is due when the interval is reached"
    (is (true? (maintenance/task-due? (first test-tasks)))))
  (testing "A task is not due before the interval"
    (is (false? (maintenance/task-due? (second test-tasks))))))

(deftest due-tasks-test
  (testing "Returns only tasks that are due"
    (is (= ["Oil change"]
           (map :name (maintenance/due-tasks test-tasks))))))

(deftest any-due-test
  (testing "Checks whether at least one task is due"
    (is (maintenance/any-due? test-tasks))))

(deftest no-due-tasks-test
  (testing "Returns nil when no tasks are due"
    (is (nil? (maintenance/any-due? [(second test-tasks)])))))

(deftest km-remaining-test
  (testing "Calculates the remaining kilometers"
    (is (= 3000
           (maintenance/km-remaining (second test-tasks))))))

(deftest maintenance-overview-test
  (testing "Creates an overview of maintenance tasks"
    (is (= 2
           (:total-tasks (maintenance/maintenance-overview test-tasks))))
    (is (= 1
           (:due-count (maintenance/maintenance-overview test-tasks))))))
