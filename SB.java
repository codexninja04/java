import java.io.*;
import java.util.*;
public class SB {
    static class Vech {
        int id, prio, arri, dur;
        int deadline, reservat;
        Vech(int id, char type, int arriv, int dura,
             int maxWait, int reserve) {
            this.id = id;
            this.prio = "AFPVN".indexOf(type);
            this.arri = arriv;
            this.dur = dura;
            this.deadline = arriv + maxWait;
            this.reservat = reserve;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader bc = new BufferedReader(
                new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bc.readLine());
        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        TreeSet<Integer> events = new TreeSet<>();
        Map<Integer, List<Vech>> arriva = new HashMap<>();
        List<List<Vech>> reservations = new ArrayList<>();
        for (int x = 0; x <= B; x++) {
            reservations.add(new ArrayList<Vech>());
        }
        for (int i = 0; i < A; i++) {
            st = new StringTokenizer(bc.readLine());
            int id = Integer.parseInt(st.nextToken());
            char type = st.nextToken().charAt(0);
            int arive = Integer.parseInt(st.nextToken());
            int durr = Integer.parseInt(st.nextToken());
            int maxWait = Integer.parseInt(st.nextToken());
            int charge = Integer.parseInt(st.nextToken());
            int reservation = Integer.parseInt(st.nextToken());
            Vech v = new Vech(id, type, arive,
                    durr, maxWait, reservation);
            if (charge == -1) {
                arriva.computeIfAbsent(arive,
                        x -> new ArrayList<Vech>()).add(v);
                events.add(arive);
                events.add(v.deadline);
            } else {
                reservations.get(charge).add(v);
                events.add(reservation);
            }
        }
        for (List<Vech> list : reservations) {
            list.sort(Comparator.comparingInt(v -> v.reservat));
        }
        TreeSet<Vech> waiting = new TreeSet<>(
                Comparator.comparingInt((Vech v) -> v.prio)
                        .thenComparingInt(v -> v.arri)
                        .thenComparingInt(v -> v.id));
        int[] busyUntil = new int[B + 1];
        int[] next = new int[B + 1];
        int maxWaitingTime = 0;
        int vechileLeft = 0;
        while (!events.isEmpty()) {
            int h = events.pollFirst();
            List<Vech> incoming = arriva.get(h);
            if (incoming != null)
                waiting.addAll(incoming);
            for (int p = 1; p < B+1; p++) {
                List<Vech> list = reservations.get(p);
                if (next[p] <= list.size()-1) {
                    Vech v = list.get(next[p]);
                    if (v.reservat == h) {
                        busyUntil[p] = h + v.dur;
                        events.add(busyUntil[p]);
                        maxWaitingTime = Math.max(
                                maxWaitingTime, h - v.arri);
                        next[p]++;
                    }
                }
            }
            for (int c = 1; c <= B && !waiting.isEmpty(); c++) {
                if (busyUntil[c] > h)
                    continue;
                List<Vech> list = reservations.get(c);
                int limit = next[c] <= list.size()-1
                        ? list.get(next[c]).reservat
                        : Integer.MAX_VALUE;
                Iterator<Vech> it = waiting.iterator();
                while (it.hasNext()) {
                    Vech v = it.next();
                    if (h + v.dur >= limit+1)
                        continue;
                    busyUntil[c] = h + v.dur;
                    events.add(busyUntil[c]);
                    maxWaitingTime = Math.max(
                            maxWaitingTime, h - v.arri);
                    it.remove();
                    break;
                }
            }
            Iterator<Vech> it = waiting.iterator();
            while (it.hasNext()) {
                Vech v = it.next();
                if (v.deadline <= h) {
                    it.remove();
                    vechileLeft++;
                }
            }
        }
        System.out.print(maxWaitingTime + " " + vechileLeft);
    }
}
