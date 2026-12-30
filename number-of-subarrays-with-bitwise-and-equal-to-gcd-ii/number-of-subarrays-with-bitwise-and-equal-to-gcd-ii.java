IndexedGcdAnd lastCurrent = currentStates.getLast();

                if(lastCurrent.gcd() == gcd && lastCurrent.bitwiseAnd() == bitwiseAnd) {
                    currentStates.removeLast();
                    currentStates.add(new IndexedGcdAnd(gcd, bitwiseAnd, state.start(), lastCurrent.end()));
                } else {
                    currentStates.add(new IndexedGcdAnd(gcd, bitwiseAnd, state.start(), state.end()));
                }
            }

  

            for(IndexedGcdAnd state: currentStates) {
                if(state.gcd() == state.bitwiseAnd()) {
                    int l = state.start() + 1;
                    int r = state.end() + 1;

                    update(bit1, l, 1);
                    update(bit1, r + 1, -1);

                    update(bit2, l, (l - 1) * 1);
                    update(bit2, r + 1, -1 * r);
                }
            }

            while(q < queriesToProcess.size() && queriesToProcess.get(q).end() <= i) {
                int l = queriesToProcess.get(q).start();
                int r = queriesToProcess.get(q).end();
                answers[queriesToProcess.get(q).index()] = prefSum(bit1, bit2, r + 1) - prefSum(bit1, bit2, l);
                q ++;
            }

            states = currentStates;
        }

        return answers;
        
    }
}