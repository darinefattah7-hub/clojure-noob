(ns clojure-noob.chapter3-exercises) 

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

(defn symmetrize-alien-body-parts
  "Creates 5 symmetrical versions for aliens"
  [asym-body-parts]
  (loop [remaining-asym-parts asym-body-parts ;; remaining parts to process
         final-body-parts []] ;; final parts to return
    (if (empty? remaining-asym-parts) ;; no more parts to process
      final-body-parts ;; return the final parts
      (let [[part & rest-parts] remaining-asym-parts ;; destructure the first part and the rest
            name (:name part)  ; Get the name
            new-parts (map #(hash-map :name (str "part-" % "-" name) ;; create new parts with names 
                                      :size (:size part))
                           (range 1 6))]  ; 
        (recur rest-parts
               (into final-body-parts (conj new-parts part))))))) 

;; in use
(def body-prts [{:name "arm" :size 3} {:name "leg" :size 4}])
(symmetrize-alien-body-parts body-prts)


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

(first [1 2 3])
(rest [1 2 3])
(cons 0 [1 2 3]) 

(map inc [1 2 3])
(map #(* % 2 ) [1 2 3])

 (defn format-name [person]
  (str (:first person) " " (:last person)))

(map format-name [ {:first "JOHN" :last "DOE"}
                  { :first "Jane" :last "Smith"}])


;; {} -> map
;; [] -> vector
;; () -> list/sequence
;; declare functions used below to avoid unresolved-symbol errors when
;; stats is evaluated before their definitions
(declare sum avg)

(defn stats [numbers]
  (map #(% numbers) [sum count avg max min])) ;; # is for anonymous function, % is the argument passed to the function
 ;; take a collection of numbers and return a collection of stats about them
;; sum min avg etc are functions that take a collection of numbers and return a single number
;; map collects all of the results into a sequence and returns it
 
(defn sum [numbers]
  (reduce + numbers)) ;; reduce takes a function and a collection and applies the function to the collection, returning a single value
 
(defn avg [numbers]
  (/ (sum numbers) (count numbers)));; avg takes a collection of numbers and returns the average, which is the sum divided by the count of the numbers

;; reduce combines elements into a single value
;; also needed to build a new data structure from a sequence of values
;;also when we need to process data while maintaining state, like when we need to keep track of the current sum and count of numbers while calculating the average
 (take 3 [1 2 3 4 5]) ;; take takes a number and a collection and returns a new collection with the first n elements of the original collection
(drop 3 [1 2 3 4 5])  ;; ->  everything after first 3 (4 5)

(filter even? [1 2 3 4 5]) ;; filter takes a predicate function and a collection and returns a new collection with only the elements that satisfy the predicate
;; concat used for joining sequences together 
(concat [1 2] [3 4]) ;; -> (1 2 3 4)
(sort-by count ["aaa" "c" "bb"])  ;; -> ("c" "bb" "aaa")
(defn expensive-computation [n]
  (* n n))
(def example-lazy-seq (map expensive-computation (range 1000000))) ;; example-lazy-seq is a lazy sequence that will only compute the values when they are needed
(first example-lazy-seq)
(first example-lazy-seq)
(second example-lazy-seq)


;; core-functions-in-depth exercises
