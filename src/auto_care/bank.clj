(ns auto-care.bank)

(def account-a
  (ref {:owner "Tijana"
        :balance 1000}))

(def account-b
  (ref {:owner "Marija"
        :balance 500}))

(defn transfer [from to amount]
  (dosync
    (when (and (pos? amount)
               (>= (:balance @from) amount))
      (alter from update :balance - amount)
      (alter to update :balance + amount))))