class MyCalendarTwo {

    List<int[]> bookings;
    List<int[]> overlaps;

    public MyCalendarTwo() {
        bookings = new ArrayList<>();
        overlaps = new ArrayList<>();
    }

    public boolean book(int start, int end) {
        for(int[] arr : overlaps) {
            if(start < arr[1] && end > arr[0]) {
                return false;
            }
        }
        for(int[] arr : bookings) {
            int s = Math.max(start, arr[0]);
            int e = Math.min(end, arr[1]);

            if(s < e) {
                overlaps.add(new int[]{s, e});
            }
        }

        bookings.add(new int[]{start, end});

        return true;
    }
}