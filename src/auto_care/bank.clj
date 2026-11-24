(ns auto-care.bank)

(def account-a
  (ref {:owner "Tijana"
        :balance 1000}))

(def account-b
  (ref {:owner "Marija"
        :balance 500}))

(defn valid-transfer? [from amount]
  (and (pos? amount)
       (>= (:balance @from) amount)))

(defn alter-balance [from to amount]
  (alter from update :balance - amount)
  (alter to update :balance + amount))

(defn transfer [from to amount]
  (dosync
    (if  (valid-transfer? from amount)
      (alter-balance from to amount)
      (throw (ex-info "Invalid transfer" {:amount amount})))))