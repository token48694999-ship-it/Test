class test {
    public int thirdMax(int[] nums) {
        Long max1 = null;
        Long max2 = null;
        Long max3 = null;

        for (Integer n : nums) {
            // Bỏ qua nếu số đã tồn tại trong top 3
            if (n.equals(max1) || n.equals(max2) || n.equals(max3)) {
                continue;
            }

            // Đẩy các giá trị xuống khi tìm thấy số lớn hơn
            if (max1 == null || n > max1) {
                max3 = max2;
                max2 = max1;
                max1 = (long) n;
            } else if (max2 == null || n > max2) {
                max3 = max2;
                max2 = (long) n;
            } else if (max3 == null || n > max3) {
                max3 = (long) n;
            }
        }

        // Nếu không có số lớn thứ 3, trả về số lớn nhất
        return max3 == null ? max1.intValue() : max3.intValue();
    }
}