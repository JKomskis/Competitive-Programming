import java.util.*;
import java.io.*;

public class CF704A {
	public static void main(String[] args) {
		FastScanner in = new FastScanner();
		PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out), true);
		
		int numApps = in.nextInt();
		int numEvents = in.nextInt();
		
		int unreadNotifications = 0;
		
		Queue<Notification> allNotifications = new LinkedList<>();
		int allNotificationsDismissed = 0;
		
		HashMap<Integer, ArrayList<Notification>> appNotifications = new HashMap<>();
		
		for(int i = 0; i < numEvents; ++i){
			int eventType = in.nextInt();
			
			switch(eventType) {
				case 1: {
					int app = in.nextInt();
					Notification newNotification = new Notification();
					allNotifications.offer(newNotification);
					
					ArrayList<Notification> notifications = appNotifications.getOrDefault(app, new ArrayList<Notification>());
					notifications.add(newNotification);
					appNotifications.put(app, notifications);
					
					++unreadNotifications;
					
					break;
				}
				case 2: {
					int app = in.nextInt();
					ArrayList<Notification> notifications = appNotifications.getOrDefault(app, new ArrayList<Notification>());
					
					for(Notification notification: notifications) {
						if(notification.unread) {
							notification.markRead();
							--unreadNotifications;
						}
					}
					
					appNotifications.put(app, new ArrayList<Notification>());
				
					break;
				}
				case 3: {
					int notificationsToRead = in.nextInt();
					
					if(notificationsToRead <= allNotificationsDismissed) break;
					
					for(int j = 0; j < notificationsToRead - allNotificationsDismissed; ++j) {
						Notification notification = allNotifications.poll();
						
						if(notification.unread) {
							notification.markRead();
							--unreadNotifications;
						}
					}
					
					allNotificationsDismissed = notificationsToRead;
				
					break;
				}
			}
			
			out.println(unreadNotifications);
		}
	}
}

class Notification{
	public boolean unread;
	
	public Notification() {
		unread = true;
	}
	
	public void markRead() {
		unread = false;
	}
}


 class FastScanner  {
        BufferedReader br;
        StringTokenizer st;
        public FastScanner(Reader in) {
            br = new BufferedReader(in);
        }
        public FastScanner() {
            this(new InputStreamReader(System.in));
        }
        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }
        int nextInt() {
            return Integer.parseInt(next());
        }
        long nextLong() {
            return Long.parseLong(next());
        }
        double nextDouble() {
            return Double.parseDouble(next());
        }
        String readNextLine() {
            String str = "";
            try {
                str = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return str;
        }
        int[] readIntArray(int n) {
            int[] a = new int[n];
            for (int idx = 0; idx < n; idx++) {
                a[idx] = nextInt();
            }
            return a;
        }
        long[] readLongArray(int n) {
            long[] a = new long[n];
            for (int idx = 0; idx < n; idx++) {
                a[idx] = nextLong();
            }
            return a;
        }
    }