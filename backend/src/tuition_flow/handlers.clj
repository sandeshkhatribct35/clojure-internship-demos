(ns tuition-flow.handlers)

(defn health-handler
  [_request]
  {:status 200
   :headers {"Content-Type" "application/json"}
   :body "{\"status\":\"ok\",\"application\":\"TuitionFlow API\"}"})
