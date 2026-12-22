;;
;;  Copyright © Henning Jansen henning.jansen@jansenh.no 2025-2027
;;
;;  Distributed under the Eclipse Public License version 2.0 as
;;  described in the README file under the root of this project.
;;
;; -----------------------------------------------------------------------------
(ns notebooks.gamestates
  (:require [dev :as dev] 
            [hiccup2.core :as h]
            [jansenh.clj-baduk.engine :as engine]
            [jansenh.clj-baduk.utilities :as util]
            [scicloj.kindly.v4.kind :as kind]))

;;  Clj-Baduk Clay Notebook - Gamestates
;;  ====================================
;;
;;  Description
;;  -----------
;;
;;  The implementation is based on tooling within the Clojure and Noj
;;  sphere: Clay, Kindly et al.
;;
;;  Visualization tools in use are from the JavaScript sphere of tooling
;;  and a Clojure Hiccup HTML custom renderer for the Clj-baduk Go board
;;  representation
;;
;;  NOTE: We got a tricky and ugly deps here, `[dev :as dev]`
;;        This one is required for the tools.clojure to start
;;        the Clay from a terminal REPL. Let's leave it here
;;        for now....
;;
;; -----------------------------------------------------------------------------

(def empty-game
  "Empty 13x13 gamestate."
  {:board          (util/empty-board-vector 13)
   :current-player :black})

(def patterned-game
  "Scattered stones from utilities/patterned-board."
  {:board          (util/patterned-board 13)
   :current-player :black})

(def opening-game
  "A small opening sequence, placed with engine/update-position-at-board."
  (reduce (fn [game stone-map]
            (update game :board #(engine/update-position-at-board stone-map %)))
          (assoc empty-game :current-player :white)
          [(util/stone :black 3 3)
           (util/stone :white 5 5)
           (util/stone :black 3 5)
           (util/stone :white 5 3)]))

(def example-game
  "A mid-game 9x9 gamestate, as captured from the Swing board (see dev.clj)."
  {:board          [[:black nil nil nil :black nil nil nil :white]
                    [:white nil nil nil nil nil nil nil :black]
                    [:black nil nil nil nil nil nil nil :white]
                    [:white nil nil nil nil nil nil nil :black]
                    [:black nil nil nil :black nil nil nil :white]
                    [:white nil nil nil nil nil nil nil :black]
                    [:black nil nil nil nil nil nil nil :white]
                    [:white nil nil nil nil nil nil nil :black]
                    [:black nil nil nil :white nil nil nil :white]]
   :current-player :white})

^:kind/hiccup
(dev/board->hiccup (:board example-game))


