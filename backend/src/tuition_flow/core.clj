(ns tuition-flow.core
  (:require [ring.adapter.jetty :as jetty]
            [tuition-flow.routes :as routes]))

(defn -main
  [& _args]
  (jetty/run-jetty routes/app
                   {:port 3000
                    :join? true}))
