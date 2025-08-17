(ns amiorin.rama-cdp.telemetry-init
  (:require [io.pedestal.metrics.otel :as otel])
  (:import (io.opentelemetry.api GlobalOpenTelemetry)))

(defn metric-source
  "Wraps the meter obtained from GlobalOpenTelemetry, with an
  instrumentation scope name of amiorin.rama-cdp.metrics."
  []
  (-> (GlobalOpenTelemetry/getMeter "amiorin.rama-cdp.metrics")
      (otel/wrap-meter)))

(defn tracing-source
  "Returns the tracer obtained from GlobalOpenTelementry, with an
  instrumentation scope name of amiorin.rama-cdp.tracing."
  []
  (GlobalOpenTelemetry/getTracer "amiorin.rama-cdp.tracing"))
