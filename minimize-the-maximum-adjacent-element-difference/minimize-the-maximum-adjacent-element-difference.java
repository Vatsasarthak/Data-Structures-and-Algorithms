return false;
                    }
                } else if (i == n - 1) {
                    if (temp[i - 1] != -1) {
                        if (Math.abs(temp[i - 1] - from) <= mid) {
                            temp[i] = from;
                        } else if (Math.abs(temp[i - 1] - to) <= mid) {
                            temp[i] = to;
                        }else
                            return false;
                    }
                } else {
                    if (temp[i - 1] == -1) {
                        if (Math.abs(temp[i + 1] - from) <= mid) {
                            temp[i] = from;
                        } else if (Math.abs(temp[i + 1] - to) <= mid) {
                            temp[i] = to;
                        } else
                            return false;
                    } else {
                        if (temp[i + 1] == -1) {
                            if (Math.abs(temp[i - 1] - from) <= mid) {
                                temp[i] = from;
                            } else if (Math.abs(temp[i - 1] - to) <= mid) {
                                temp[i] = to;
                            } else
                                return false;
                        } else {

                            if (Math.abs(temp[i - 1] - from) <= mid && Math.abs(temp[i + 1] - from) <= mid)
                                temp[i] = from;
                            else if (Math.abs(temp[i - 1] - to) <= mid && Math.abs(temp[i + 1] - to) <= mid)
                                temp[i] = to;
                            else
                                return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}