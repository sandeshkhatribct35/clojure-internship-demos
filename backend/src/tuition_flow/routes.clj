(ns tuition-flow.routes
  (:require [reitit.ring :as ring]
            [tuition-flow.handlers :as handlers]))

(def app
  (ring/ring-handler
   (ring/router
    [["/api/health"
      {:get handlers/health-handler}]])))
