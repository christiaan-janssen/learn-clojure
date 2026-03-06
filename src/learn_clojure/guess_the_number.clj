(ns learn-clojure.guess-the-number)

(defn get-use-input
  "Promt the user for a number and retrun it as an int"
  []
  (println "Please give me a number between 1 and 10")
  (Integer/parseInt (read-line)))

(defn guess
  "The classic guess the number game"
  []
  (let [[number user-input]
        [(rand-int 10) (get-use-input)]]
     (if (== user-input number)
       (println "Yes")
       (println "No"))))
