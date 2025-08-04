package sec01.exam04;

public class RemoteControlExample {

	public static void main(String[] args) {
		RemoteControl rc;
//		rc = new Television();
		rc = new RemoteControl() {

			@Override
			public void turnOn() {
				System.out.println("Video를 켭니다.");
				
			}

			@Override
			public void turnOff() {
				System.out.println("Video를 끕니다.");
				
			}

			@Override
			public void setVolume(int volume) {
				// TODO Auto-generated method stub
				
			}
		};
		
		
		
		
		
		
		rc.turnOn();
		rc.setVolume(3);
		rc.turnOff();

	}

}
