(ns learn-clojure.core
  (:require [learn-clojure.guess-the-number :refer [guess]])
  (:gen-class))

(defn -main
  "I don't do a whole lot ... yet."
  [& args]
  (guess))

(comment
  (-main))
