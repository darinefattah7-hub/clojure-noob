(ns clojure-noob.chapter4-exercises
  (:require [clojure.string :as str]))
 (ns clojure-noob.chapter4-exercises
   (:require [clojure.string :as str]))
 

 ;; helper function to convert string to integer
 (defn str->int
   "Convert a string to an integer"
   [s]
   (Integer. s)) ;; this will throw an exception if the string is not a valid integer
 
 (defn parse-csv
   "Convert a CSV string into rows of columns"
   [string]
   (map #(str/split % #",")
        (str/split string #"\n"))) ;; this will split the string into lines and then split each line by commas
 
 (defn mapify-vampire
   "Convert rows of data into a sequence of maps"
   [rows]
   (let [vamp-keys [:name :glitter-index]
         conversions {:name identity
                      :glitter-index str->int} ;; this will convert the glitter-index from string to integer
         convert (fn [vamp-key value]
                   ((get conversions vamp-key) value))]
     (map (fn [unmapped-row]
            (reduce (fn [row-map [vamp-key value]]
                      (assoc row-map vamp-key (convert vamp-key value))) ;; this will apply the conversion function to each value based on its key
                    {}
                    (map vector vamp-keys unmapped-row)))
          rows)))
 
 (defn glitter-filter
   "Filter records by minimum glitter index"
   [minimum-glitter records]
   (filter #(>= (:glitter-index %) minimum-glitter) records)) ;; this function will filter the records based on the glitter-index value
 
;; Exercise 1 
 
 (defn get-vampire-names
   "Return a list of names with glitter index >= minimum-glitter"
   [minimum-glitter]
   (->> "suspects.csv"
        slurp
        parse-csv
        mapify-vampire
        (glitter-filter minimum-glitter)
        (map :name))) ;; this function will return the names of vampires with glitter index greater than or equal to the specified minimum
 ;; exercise 2
 (defn append-suspect
   "Append a new suspect to the list of suspects"
   [suspects new-suspect]
   (conj suspects new-suspect)) ;; this function will add a new suspect to the existing list of suspects
 
 ;; exercise 3
 (defn validate-suspect
   "Validate that a record has required keys and valid values"
   [validators record]
   (every? (fn [[key pred]] ;; iterate over each key-predicate pair in the validators map
             (when (contains? record key)
               (pred (get record key))))
           validators)) ;; this function will check if the record has all the required keys and if the values are valid based on the provided predicates
 
 ;; exercise 4
 
 (defn maps->csv
   "Convert a sequence of maps back to a CSV string"
   [records]
   (if (empty? records)
     ""
     (let [keys (keys (first records)) ;; get the keys from the first record to use as headers
           header (str/join "," (map name keys)) ;; create the header row by joining the keys with commas
           rows (map #(str/join "," (map % keys)) records)] ;; create the data rows by joining the values of each record with commas
       (str/join "\n" (cons header rows))))) ;; this function will convert the sequence of maps back into a CSV string format, with the first row as headers and subsequent rows as data
 
 
 ;; in use
 
 (comment
   ;; Test the entire workflow
 
   ;; 1. Load data
   (def suspects (mapify-vampire (parse-csv (slurp "suspects.csv"))))
 
   ;; 2. Exercise 1: Get names with glitter >= 3
   (get-vampire-names 3)
   ;; => ("Edward Cullen" "Jacob Black" "Carlisle Cullen")
 
   ;; 3. Exercise 2: Append a new suspect
   (append-suspect suspects {:name "Dracula" :glitter-index 9})
 
   ;; 4. Exercise 3: Validate data
   (def validators
     {:name string?
      :glitter-index #(and (integer? %) (<= 0 % 10))})
 
   (validate-suspect validators {:name "Dracula" :glitter-index 9})
   ;; => true
 
   (validate-suspect validators {:name "Dracula" :glitter-index 15})
   ;; => false
 
   ;; 5. Exercise 4: Convert back to CSV
   (maps->csv suspects)
   ;; => "name,glitter-index\nEdward Cullen,10\n..."
 
 )