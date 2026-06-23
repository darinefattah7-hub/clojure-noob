(ns clojure-noob.core) 

(defn inc-maker 
  "Create a custom incrementer function"
 [n]
  (fn [x] (+ x n)))


  
  
;; exercise 1
(defn add-100 [n]
  (+ n 100))

;; in use 
(add-100 10)


;; exercise 2

(defn dec-maker [y]
  (fn [z] (- z y)))

;; in use 
(def dec9 (dec-maker 9))
(dec9 10) 

;; exercise 3

(defn mapset [function collection]
  (set (map function collection)))

;; usage 
(mapset inc [1 2 3 4 ])

;; exercise 4 

(defn symmetrize-body-parts
  "Expects a seq of maps that have a :name and :size"
  [asym-body-parts]
  (loop [remaining-asym-parts asym-body-parts ;; first variable , and the value of the first variable 
         final-body-parts []] ;; second variable , and the value of the second variable which is an empty list
    (if (empty? remaining-asym-parts)  ;; checks if list is empty ( remaing-asym-parts )
      final-body-parts ;; if it is empty return the final-body-parts
      (let [[part & rest-parts] remaining-asym-parts ;;split/ gets the first part
        new-part {:name (str "right-" (:name part)) ;; creates a new part with the name "right-" and the size of the original part
                      :size (:size part)}] ;; gets the size of the original part
           (recur rest-parts ;; calls the loop again with the rest of the parts
                  (into final-body-parts [part new-part])))))) ;; adds the original part and the new part to the final-body-parts list


;; in use
(def body-prts [{:name "arm" :size 3} {:name "leg" :size 4}])
(symmetrize-body-parts body-prts)


;; last exercise 

(defn symmetrize-parts
  "Generalized symmetry for any number of parts"
  [asym-body-parts num-parts]
  (loop [remaining-asym-parts asym-body-parts
         final-body-parts []]
    (if (empty? remaining-asym-parts)
      final-body-parts
      (let [[part & rest-parts] remaining-asym-parts
            name (:name part)
            new-parts (map #(hash-map :name (str "part-" % "-" name)
                                      :size (:size part))
                           (range 1 (inc num-parts)))]
        (recur rest-parts
               (into final-body-parts (conj new-parts part)))))))