(ns amiorin.rama-cdp.main
  "Runs the amiorin/rama-cdp service."
  (:require [io.pedestal.connector :as connector]
            [io.pedestal.log :as log]
            [io.pedestal.http.http-kit :as hk]
            [amiorin.rama-cdp.connector :refer [connector-map]]))

(defn- log-startup
  [connector-map]
  (log/info :msg "Service amiorin/rama-cdp startup"
            :port (:port connector-map))
  connector-map)

(defn start-service
  [_]
  (-> (connector-map {:join? true})
      log-startup
      (hk/create-connector nil)
      connector/start!))

