class Restaurant {
    private Table [] tables;
    @Override
    public String toString() {
        String s = "";
        for (int i = 0; i < tables.length; i++)
            s = s + "Стол номер " + (i + 1) + ": " + tables[i].toString() + "\n";
        return s;
    }
    public Restaurant(int [] a) {
        this.tables = new Table[a.length];
        for (int i = 0; i < a.length; i++)
            this.tables[i] = new Table(a[i]);
    }
    public void bringPerson(int index) {
        if (index > 0 && index <= tables.length && !tables[index - 1].getTableStatus())
            tables[index - 1].setTableStatus(true);
        else
            System.out.println("Размещение невозможно");
    }
    public void bringCompany(int index, int k) {
        if (index > 0 && index <= tables.length && !tables[index - 1].getTableStatus() && k > 0 && tables[index - 1].getTableCapacity() >= k)
            tables[index - 1].setTableStatus(true);
        else
            System.out.println("Размещение невозможно");
    }
    public void bringAvailable(int k) {
        for (int i = 0; i < tables.length; i++)
            if (!tables[i].getTableStatus() && k > 0 && tables[i].getTableCapacity() >= k) {
                tables[i].setTableStatus(true);
                return;
            }
        System.out.println("Размещение невозможно");
    }
    public void bringEfficiently(int k) {
        if ( k <= 0) {
            System.out.println("Размещение невозможно");
            return;
        }
        int min = 0;
        int indexOfMin = 0;
        boolean noMinimum = true;
        for (int i = 0; i < tables.length; i++) {
            int n = tables[i].getTableCapacity() - k;
            if (!tables[i].getTableStatus() && n >= 0 && (n < min || noMinimum)) {
                min = n;
                indexOfMin = i;
                noMinimum = false;
            }
        }
        if (!noMinimum)
            tables[indexOfMin].setTableStatus(true);
        else
            System.out.println("Размещение невозможно");
    }
    public void clearTable(int index) {
        if (index > 0 && index <= tables.length)
            tables[index - 1].setTableStatus(false);
        else
            System.out.println("Стола с указанным номером не существует");
    }
    public void bringCompanyNearby(int k) {
        if (k <= 0) {
            System.out.println("Размещение невозможно");
            return;
        }
        for (int i = 0; i < tables.length; i++) {
            if (tables[i].getTableStatus())
                continue;
            int sum = 0;
            int j = i;
            while (j < tables.length && !tables[j].getTableStatus()) {
                sum += tables[j].getTableCapacity();
                if (sum >= k) {
                    for (int t = i; t <= j; t++)
                        tables[t].setTableStatus(true);
                    return;
                }
                j++;
            }
        }
        System.out.println("Размещение невозможно");
    }
    public void bringEfficientlyNearby(int k) {
        if (k <= 0) {
            System.out.println("Размещение невозможно");
            return;
        }
        int minSurplus = Integer.MAX_VALUE;
        int bestStart = -1;
        int bestEnd = -1;
        for (int i = 0; i < tables.length; i++) {
            if (tables[i].getTableStatus())
                continue;
            int sum = 0;
            for (int j = i; j < tables.length && !tables[j].getTableStatus(); j++) {
                sum += tables[j].getTableCapacity();
                if (sum >= k) {
                    int surplus = sum - k;
                    if (surplus < minSurplus) {
                        minSurplus = surplus;
                        bestStart = i;
                        bestEnd = j;
                    }
                    break;
                }
            }
        }
        if (bestStart != -1) {
            for (int t = bestStart; t <= bestEnd; t++)
                tables[t].setTableStatus(true);
        }
        else {
            System.out.println("Размещение невозможно");
        }
    }
}
