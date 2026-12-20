package thread;

public class Test03 {

	public static void main(String[] args) {

		HpPrinter hp = new HpPrinter();

		Thread th1 = new Thread(() -> {

			for (int i = 0; i <= 5; i++) {
				hp.printing();
			}

		});
		Thread th2 = new Thread(() -> {

			for (int i = 0; i <= 5; i++) {
				hp.refilCortage();
			}

		});

		th2.start();
		th1.start();

	}
}
