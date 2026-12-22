(ns notebooks.notebook
  (:require [user :as user]
            [scicloj.clay.v2.api :as clay]
            [tablecloth.api :as tc]))

;;  Clj-Baduk Clay Notebook
;;  =======================
;;
;;  Description
;;  -----------
;;
;;  The implementation is based on Clojure with Noj, Clay, TableCloth et al.
;;  This is the main Notebook, serviving as catalogue and startingpoint.
;;
;;
;; -----------------------------------------------------------------------------
;;  Copyright © Henning Jansen henning.jansen@jansenh.no 2025-2027
;;  Distributed under the Eclipse Public License version 2.0 as
;;  described in the README file under the root of this project.
;;
;; -----------------------------------------------------------------------------
;;

(comment

  "Clay specifics
   --------------
   - rendering and behaviour"

  (clay/make! {:format [:html]
               :source-path ["notebooks/notebook.clj" "notebooks/gamestates.clj"]
               :title "Clj-Baduk"
               :browse true
               :show true
               :live-reload true
               :hide-ui-header true
               :hide-info-line true
               :hide-code true})

  ;;------------------------------------------------------------------>  comment
  ;;
  )
