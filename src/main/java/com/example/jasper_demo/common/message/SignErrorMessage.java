package com.example.jasper_demo.common.message;

import java.util.HashMap;
import java.util.Map;

public class SignErrorMessage {
    private SignErrorMessage() {
        throw new IllegalStateException("Utility class");
    }

    public static final Map<String, String> signListErrors = new HashMap<>();

    static {
        signListErrors.put("53", "Yêu cầu xác thực hai yếu tố cho tài khoản này!");
        signListErrors.put("10000", "Không tìm thấy tài khoản cho email đăng nhập hsm!");
        signListErrors.put("10001", "Tài khoản chưa được kích hoạt");
        signListErrors.put("10002", "Tài khoản bị khóa hoặc bị xóa");
        signListErrors.put("10003", "Mật khẩu thứ hai chưa được đặt");
        signListErrors.put("10011", "OTP is invalid");
        signListErrors.put("11001", "Không có gói dịch vụ hợp lệ cho tài khoản hiện tại");
        signListErrors.put("11002", "ServiceGroupID không hợp lệ");
        signListErrors.put("11003", "Gói dịch vụ đã hết hạn hoặc vượt quá giới hạn số lượng chữ ký");
        signListErrors.put("12001", "Loại tệp đầu vào không được hỗ trợ");
        signListErrors.put("13001", "Không tìm thấy chứng thư số");
        signListErrors.put("13002", "Chứng thư số và tài khoản không khớp");
        signListErrors.put("13003", "Chứng thư số hết hạn");
        signListErrors.put("14001", "Không tạo được chữ ký");
        signListErrors.put("14002", "Không tìm thấy chữ ký tiêu đề PDF");
        signListErrors.put("14003", "Không có nhân viên chữ ký cho tài khoản này");
        signListErrors.put("15001", "Không thể lưu trữ tệp đã ký");
        signListErrors.put("16001", "Không tìm thấy thông tin giao dịch");
        signListErrors.put("16002", "Không tìm thấy tệp giao dịch");
        signListErrors.put("30000", "Tham số yêu cầu là bắt buộc");
        signListErrors.put("30001", "ServiceID là bắt buộc");
        signListErrors.put("30002", "ServiceID không được hỗ trợ");
        signListErrors.put("30003", "FunctionName là bắt buộc");
        signListErrors.put("30004", "FunctionName không được hỗ trợ");
        signListErrors.put("30005", "Yêu cầu xác thực tài khoản");
        signListErrors.put("30006", "Account email required");
        signListErrors.put("30010", "Invalid input");
        signListErrors.put("31001", "Tham số ServiceGroupID bắt buộc");
        signListErrors.put("31002", "Tham số CertID bắt buộc");
        signListErrors.put("32001", "Token parameter quá hạn");
        signListErrors.put("50000", "Dịch vụ lỗi nội bộ");
        signListErrors.put("50001", "Database protection error 50001");
        signListErrors.put("50002", "Database protection error 50002");
        signListErrors.put("50003", "Database protection error 50003");
        signListErrors.put("50004", "Database protection error 50004");
        signListErrors.put("50005", "Send change second pasword failed");
        signListErrors.put("50006", "OTP send failed");
        signListErrors.put("13000", "Không tìm thấy chứng thư số nào cho tài khoản ký số này");
        signListErrors.put("01", "Loại tài liệu ký không hợp lệ");
        signListErrors.put("02", "Phương thức ký không hợp lệ");
        signListErrors.put("03", "Dữ liệu ký không hợp lệ");
        signListErrors.put("04", "Meta data không hợp lệ");
        signListErrors.put("05", "Tài liệu đã ký không hợp lệ");
        signListErrors.put("06", "Tài khoản ký không tồn tại");
        signListErrors.put("07", "Tài khoản tích hợp không hợp lệ");
        signListErrors.put("08", "Tài khoản hoặc mật khẩu của tài khoản ký không đúng");
        signListErrors.put("09", "Tài khoản ký chưa được khởi tạo chứng thư số");
        signListErrors.put("10", "Chứng thư số của tài khoản ký không hợp lệ");
        signListErrors.put("11", "Sign worker của tài khoản ký chưa được khởi tạo");
        signListErrors.put("12", "Output và Input không hợp lệ");
        signListErrors.put("13", "Transaction không tồn tại");
        signListErrors.put("14", "Transaction đã bị huỷ do quá thời gian xác nhận");
        signListErrors.put("15", "Transaction đã bị người dùng huỷ");
        signListErrors.put("16", "Transaction đang đợi người dùng xác nhận");
        signListErrors.put("17", "Transaction đã hoàn thành");
        signListErrors.put("99", "Lỗi khác");
        signListErrors.put("4001", "Hết hạn xác thực");
        signListErrors.put("4002", "Dữ liệu bị từ chối ký");
        signListErrors.put("4003", "Mã xác thực lỗi");
        signListErrors.put("4004", "Lỗi ký");
    }
}

