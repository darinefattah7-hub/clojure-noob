(ns clojure-noob.chapter5-exercises)


;; exercise 1: attr function

(defn attr
  [arg]
  (comp arg :attributes))

;; exercise 2: my-comp function

(defn my-comp
  "Compose any number of functions (right to left)"
  [& funcs]
  (fn [& args]
    (loop [result (apply (last funcs) args)
           remaining (reverse (butlast funcs))]
      (if (empty? remaining)
        result
        (recur ((first remaining) result) (rest remaining))))))
;; exercise 3: my-assoc-in function

(defn my-assoc-in
  "Set a value in a nested map"
  [m [k & ks] v]
  (if ks
    (assoc m k (my-assoc-in (get m k {}) ks v))
    (assoc m k v)))

;; Usage:
(my-assoc-in {} [:a :b :c] 5)  ; => {:a {:b {:c 5}}}
(my-assoc-in {:a {:b 3}} [:a :b] 10)  ; => {:a {:b 10}}

 ;; exercise 4: update-in function

(defn add-to-attribute
  "Add a value to a character's attribute"
  [character attr-key amount]
  (update-in character [:attributes attr-key] + amount))


;; In the Peg Thing game:
(defn connect
  "Add a connection between two positions"
  [board pos destination neighbor]
  (update-in board [pos :connections] assoc destination neighbor))
 ;; exercise 5: my-update-in function

(defn my-update-in
  "Update a value in a nested map using a function"
  [m [k & ks] f & args]
  (if ks
    ;; If there are more keys, go deeper
    (assoc m k (apply my-update-in (get m k {}) ks f args))
    ;; If this is the last key, apply the function
    (assoc m k (apply f (get m k) args))))

;; Usage:
(my-update-in {:a {:b 5}} [:a :b] inc)         ; => {:a {:b 6}}
(my-update-in {:a {:b 5}} [:a :b] + 10)        ; => {:a {:b 15}}
(my-update-in {:a {:b 5}} [:a :b] * 2)         ; => {:a {:b 10}}
(my-update-in {} [:a :b] + 5)                  ; => {:a {:b 5}}




(comment
 

  ;; Exercise 2
  (def add-one (fn [x] (+ x 1)))
  (def double (fn [x] (* x 2)))
  ((my-comp add-one double) 3)  ; => 7

  ;; Exercise 3
  (my-assoc-in {} [:a :b :c] 5)  ; => {:a {:b {:c 5}}}

  ;; Exercise 4
  (update-in {:a {:b 1}} [:a :b] inc)  ; => {:a {:b 2}}

  ;; Exercise 5
  (my-update-in {:a {:b 5}} [:a :b] inc)  ; => {:a {:b 6}}
  (my-update-in {:a {:b 5}} [:a :b] + 10) ; => {:a {:b 15}}
  )