(ns clojure-noob.core-test
  (:require [clojure.test :refer :all]
            [clojure-noob.core :refer :all]))

(deftest test-add-100
  (testing "Add 100 to numbers"
    (is (= 105 (add-100 5)))
    (is (= 90 (add-100 -10)))
    (is (= 100 (add-100 0)))))

(deftest test-dec-maker
  (testing "dec-maker creates subtraction functions"
    (let [dec9 (dec-maker 9)]
      (is (= 1 (dec9 10)))
      (is (= 91 (dec9 100)))
      (is (= -1 (dec9 8)))))
  (testing "Different decrement amounts"
    (let [dec5 (dec-maker 5)]
      (is (= 5 (dec5 10)))
      (is (= 95 (dec5 100))))))

(deftest test-mapset
  (testing "mapset applies function and returns set"
    (is (= #{2 3} (mapset inc [1 1 2 2])))
    (is (= #{2 4 6} (mapset #(* 2 %) [1 2 3 3])))
    (is (= #{1 4 9} (mapset #(* % %) [1 2 3]))))
  (testing "Removes duplicates"
    (is (= #{2} (mapset inc [1 1 1 1])))
    (is (= #{2 4} (mapset #(* 2 %) [1 1 2 2]))))
  (testing "Works with different collection types"
    (is (= #{2 3} (mapset inc [1 1 2 2])))      ; vector
    (is (= #{2 3} (mapset inc '(1 1 2 2))))     ; list
    (is (= #{2 3} (mapset inc #{1})))))   ; set

(deftest test-symmetrize-alien
  (testing "Alien symmetry creates 5 parts"
    (let [parts [{:name "arm" :size 3}]
          result (symmetrize-alien-body-parts parts)]
      (is (= 6 (count result)))  ; 1 original + 5 new
      (is (= "arm" (:name (first result))))
      (is (= "part-1-arm" (:name (second result))))
      (is (= "part-5-arm" (:name (last result))))))
  (testing "Works with multiple parts"
    (let [parts [{:name "arm" :size 3} {:name "leg" :size 4}]
          result (symmetrize-alien-body-parts parts)]
      (is (= 12 (count result))))))  ; 2 original + 10 new

(deftest test-symmetrize-parts
  (testing "Generalized symmetry works for any number"
    (let [parts [{:name "arm" :size 3}]]
      (is (= 3 (count (symmetrize-parts parts 2))))  ; 1 + 2 = 3
      (is (= 4 (count (symmetrize-parts parts 3))))  ; 1 + 3 = 4
      (is (= 6 (count (symmetrize-parts parts 5))))  ; 1 + 5 = 6
      (is (= 11 (count (symmetrize-parts parts 10)))))) ; 1 + 10 = 11
  (testing "Correct naming"
    (let [parts [{:name "arm" :size 3}]
          result (symmetrize-parts parts 3)]
      (is (= "arm" (:name (first result))))
      (is (= "part-1-arm" (:name (second result))))
      (is (= "part-2-arm" (:name (nth result 2))))
      (is (= "part-3-arm" (:name (nth result 3)))))))