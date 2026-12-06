(defproject auto-care "0.1.0-SNAPSHOT"
  :description "FIXME: write description"
  :url "https://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.12.2"]
                 [cheshire "6.0.0"]]

  :main auto-care.core

  :plugins [[lein-midje "3.2.2"]]

  :profiles {:dev {:dependencies [[midje "1.10.10"]]}}

  :repl-options {:init-ns auto-care.core})
