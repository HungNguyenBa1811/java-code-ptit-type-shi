import java.util.*;

import test.Student;
import vn.edu.ptit.*;
import view.*;

class PaymentController {
    private final Invoice invoice;

    public PaymentController() {
        Scanner sc = new Scanner(System.in);
        String id = sc.nextLine();
        String name = sc.nextLine();
        Student stud = new Student(id, name);
        int n = sc.nextInt();
        sc.nextLine();
        int credit = 0;
        ArrayList<Subject> _sub = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            String _code = sc.nextLine();
            String _name = sc.nextLine();
            int _credit = sc.nextInt();
            sc.nextLine();
            credit += _credit;
            _sub.add(new Subject(_name, _code, _credit));
        }
        String __code = sc.nextLine();
        String __name = sc.nextLine();
        double __price = sc.nextDouble();
        sc.close();
        Rule __rule = new Rule(__code, __name, __price);
        double res = __price * credit;
        invoice = new Invoice(__rule);
        invoice.setSt(stud);
        invoice.setAlSubject(_sub);
        invoice.setAmount(res);
    }

    public Invoice getInvoice() {
        return invoice;
    }
}

public class hocphi {
    public static void main(String[] args) {
        PaymentController pc = new PaymentController();
        // Output for test
        Invoice invoice = pc.getInvoice();
        InvoiceView.show(invoice);
    }
}