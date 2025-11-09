package SimpleYoutubeSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("Simple Youtube System");

        // Simple Design system idea.

        // Youtube Channel.
        // User -> Normal User, Premium User

        // User can subscribe to a YouTube channel
        // Every User has a YouTube channel, any user post a video on their YouTube channel which notifies their subscribers, Notification -> Email, SMS, WhatsApp

        // User can prefer their notification type for all channels and also for specific channels. 

        // Notification -> Statergy design pattern.

        // Notify subscribers -> observer design pattern.

        // Options 

        // Create User
        // View User Details
        // View All Users
        // Convert User to Premium
        // View Video
        // Post Video on Channel
        // View Youtube Channel Details
        // View All Youtube Channels,
        // Subscribe to Channel
        // Unsubscribe from Channel
        // Convert User to Premium
        // Exit

        // Create User Notification Options
        // 1. Notify via Email 
        // 2. Notify via SMS
        // 3. Notify via WhatsApp
        // 4. Notify via All (Default)
        // 5. Exit

        // Upload Video Listing Options
        // 1. Public (Default)
        // 2. Private
        // 3. Exit

        // Notification Options when posting a video
        // 1. Notify Subscribers (Default)
        // 2. Dont Notify Subscribers
        // 3. Exit

        // Singleton class -> YoutubeSystem
        // Factory class -> UserFactory
        // Observer Pattern -> YoutubeChannel, Subscriber
        // Strategy Pattern -> Notification Strategy
        // Builder Pattern -> Video class

        // YoutubeChannel class
        // Video class
        // Notification interface
        // EmailNotification class
        // SMSNotification class
        // WhatsAppNotification class
        // AllNotification class
        // Subscriber interface

        // YoutubeSystem class -> Singleton class to manage users and channels.
        // Create User, Delete User, Get User Details, Get All Users
        // Create Youtube Channel, Get Youtube Channel Details, Get All Youtube Channels,
        // Post Video on Channel, View Video, Subscribe to Channel, Unsubscribe from Channel,
        // Convert User to Premium

        // YoutubeChannel class -> Manages videos and subscribers.
        // attributes: name, description.
        // Post Video, Get Video Details, Get All Videos, Add Subscriber, Remove Subscriber, Notify Subscribers, View Channel Details, View Creator Details

        // Video class -> Video details.
        // Attributes: videoID, title, description, visibility (public/private)

        // User Class -> Abstract class implementing Subscriber interface.
        // Attributes: userID, name, email, notificationPreference

        // Notification interface -> notify(message)
        // EmailNotification class -> Implements Notification interface.
        // SMSNotification class -> Implements Notification interface.
        // WhatsAppNotification class -> Implements Notification interface.
        // AllNotification class -> Implements Notification interface.


        // Design Patterns i have implemented.
        // 1. Singleton Design Pattern -> YoutubeSystem class.
        // 2. Strategy Design Pattern -> Notification Strategy.
        // 3. Observer Design Pattern -> YoutubeChannel and Subscriber (User) classes.
        // 4. Builder Design Pattern -> Video class.

        YoutubeSystem youtubeSystem = YoutubeSystem.getInstance();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\n================================\n");
            System.out.println("\nSelect an option:");
            System.out.println("1. Create User");
            System.out.println("2. View User Details");
            System.out.println("3. View All User Details");
            System.out.println("4. Convert User to Premium");
            System.out.println("5. Create Youtube Channel");
            System.out.println("6. View Video");
            System.out.println("7. View All Youtube Channels");
            System.out.println("8. Subscribe To Channel");
            System.out.println("9. Unsubscribe From Channel");
            System.out.println("10. Delete User");
            System.out.println("11. Post Video On Youtube Channel");
            System.out.println("12. List All Videos on a Channel");
            System.out.println("13. List all Videos");
            System.out.println("14. Edit User Notification Preference");
            System.out.println("15. Exit");
            System.out.print("Enter your choice: ");
            String line = scanner.next().trim();
            // int choice = scanner.nextInt();

            try {
                int choice = Integer.parseInt(line);
                switch (choice) {
                    case 1:
                        System.out.print("Enter Name: ");
                        String name = scanner.next();

                        System.out.print("Enter Email: ");
                        String email = scanner.next();

                        boolean isPremiumUser = false;
                        while (true) {
                            System.out.print("Do you want to be a premium user? (yes/no, default = no): ");
                            String premiumInput = scanner.next().trim().toLowerCase();

                            if (premiumInput.equals("no")) {
                                isPremiumUser = false;
                                break;
                            } else if (premiumInput.equals("yes")) {
                                isPremiumUser = true;
                                break;
                            } else {
                                System.out.println("Invalid input. Please type 'yes' or 'no'.");
                            }
                        }

                        NotificationStratergy notificationPreference;
                        System.out.print("Choose notification preference (email/sms/whatsapp/all, default = all): ");
                        String prefInput = scanner.next().trim().toLowerCase();

                        if (prefInput.equals("email")) {
                            notificationPreference = new EmailNotification();
                        } else if (prefInput.equals("sms")) {
                            notificationPreference = new SMSNotification();
                        } else if (prefInput.equals("whatsapp")) {
                            notificationPreference = new WhatsappNotification();
                        } else {
                            if (!prefInput.equals("all")) {
                                System.out.println("Invalid input. Defaulting to 'all' notification preference.");
                            }
                            notificationPreference = new AllNotification();
                        }
                        
                        UserOptions options = new UserOptions().setPremium(isPremiumUser).setNotification(notificationPreference);

                        User user = youtubeSystem.createUser(name, email, options);
                        System.out.println("\n✅ User Created Successfully!\n" + user);
                        break;

                    // ✅ Case 2 - View single user details
                    case 2:
                        System.out.print("Enter User ID to view details: ");
                        String userId = scanner.next();
                        User foundUser = youtubeSystem.getUser(userId);
                        if (foundUser != null) {
                            System.out.println("\n📋 User Details:");
                            System.out.println(foundUser);
                        } else {
                            System.out.println("❌ User not found with ID: " + userId);
                        }
                        break;

                    // ✅ Case 3 - View all users
                    case 3:
                        System.out.println("\n📋 All Users:");
                        List<User> users = youtubeSystem.getAllUserDetails();
                        if (users.isEmpty()) {
                            System.out.println("No users found.");
                        } else {
                            for (User u : users) {
                                System.out.println(u);
                            }
                        }
                        break;

                    // ✅ Case 4 - Convert user to premium
                    case 4:
                        System.out.print("Enter User ID to convert to Premium: ");
                        String premiumUserId = scanner.next();
                        boolean converted = youtubeSystem.convertUserToPremium(premiumUserId);
                        if (converted) {
                            System.out.println("✅ User upgraded to Premium successfully!");
                        } else {
                            System.out.println("❌ Failed to upgrade — User not found or already premium.");
                        }
                        break;

                    // ✅ Case 5 - Create Youtube Channel
                    case 5:
                        System.out.print("Enter User ID to create channel for: ");
                        String channelUserId = scanner.next();
                        User channelUser = youtubeSystem.getUser(channelUserId);
                        if (channelUser == null) {
                            System.out.println("❌ User not found with ID: " + channelUserId);
                            break;
                        }

                        System.out.print("Enter Channel Name: ");
                        String channelName = scanner.next();

                        System.out.print("Enter Channel Description: ");
                        String channelDescription = scanner.next();

                        YoutubeChannel channel = youtubeSystem.createYoutubeChannel(channelUser, channelName, channelDescription);
                        System.out.println("✅ Youtube Channel created successfully!\n" + channel);
                        break;
                    
                    // ✅ Case 6 - View Video
                    case 6:
                        System.out.println("Enter User ID to view video: ");
                        String viewerUserId = scanner.next();
                        User viewerUser = youtubeSystem.getUser(viewerUserId);
                        if (viewerUser == null) {
                            System.out.println("❌ User not found with ID: " + viewerUserId);
                            break;
                        }    

                        System.out.print("Enter Video Id: ");
                        String viewVideoId = scanner.next();
                        Video foundVideo = youtubeSystem.getVideo(viewVideoId);
                        if (foundVideo != null) {
                            viewerUser.watchVideo(foundVideo);
                        } else {
                            System.out.println("❌ Video not found with ID: " + viewVideoId);
                        }
                        break;

                    // ✅ Case 7 - View All Youtube Channels
                    case 7:
                        ArrayList<YoutubeChannel> channels = youtubeSystem.getAllChannels();
                        if (channels.isEmpty()) {
                            System.out.println("No channels found.");
                        } else {
                            System.out.println("\n📋 All Youtube Channels:");
                            for (YoutubeChannel c : channels) {
                                System.out.println(c);
                            }
                        }
                        break;

                    // ✅ Case 8 - Subscribe to Channel
                    case 8:
                        System.out.print("Enter Your User ID: ");
                        String subscriberUserId = scanner.next();
                        User subscriberUser = youtubeSystem.getUser(subscriberUserId);
                        if (subscriberUser == null) {
                            System.out.println("❌ User not found with ID: " + subscriberUserId);
                            break;
                        }

                        System.out.print("Enter Channel Id to Subscribe: ");
                        String subscribeChannelId = scanner.next();
                        YoutubeChannel subscribeChannel = youtubeSystem.getYoutubeChannel(subscribeChannelId);
                        if (subscribeChannel == null) {
                            System.out.println("❌ Channel not found with Id: " + subscribeChannelId);
                            break;
                        }

                        youtubeSystem.subscribeChannel(subscriberUser, subscribeChannel);
                        System.out.println("✅ Subscribed to Channel successfully!");
                        break;

                    // ✅ Case 9 - Unsubscribe from Channel
                    case 9:
                        System.out.print("Enter Your User ID: ");
                        String unsubscribingUserId = scanner.next();
                        User unsubscribingUser = youtubeSystem.getUser(unsubscribingUserId);
                        if (unsubscribingUser == null) {
                            System.out.println("❌ User not found with ID: " + unsubscribingUserId);
                            break;
                        }

                        System.out.print("Enter Channel Id to Unsubscribe: ");
                        String unsubscribeChannelId = scanner.next();
                        YoutubeChannel unsubscribeChannel = youtubeSystem.getYoutubeChannel(unsubscribeChannelId);
                        if (unsubscribeChannel == null) {
                            System.out.println("❌ Channel not found with Id: " + unsubscribeChannelId);
                            break;
                        }

                        boolean unsubscribed = youtubeSystem.unsubscribeChannel(unsubscribingUser, unsubscribeChannel);
                        if (unsubscribed) {
                            System.out.println("✅ Unsubscribed from Channel successfully!");
                        } else {
                            System.out.println("❌ Could not unsubscribe from Channel.");
                        }

                        break;

                    // ✅ Case 10 - Delete user
                    case 10:
                        System.out.print("Enter User ID to delete: ");
                        String deleteUserId = scanner.next();
                        // ask for confirmation, your youtube channels and videos will also be deleted.
                        System.out.print("Are you sure you want to delete this user? This will also delete all their channels and videos. (yes/no): ");
                        String confirmation = scanner.next().trim().toLowerCase();
                        
                        if (!confirmation.equals("yes")) {
                            System.out.println("User deletion cancelled.");
                            break;
                        }

                        boolean deleted = youtubeSystem.deleteUser(deleteUserId);
                        if (deleted) {
                            System.out.println("🗑️ User deleted successfully!");
                        } else {
                            System.out.println("❌ User could not be deleted.");
                        }
                        break;

                    // ✅ Case 11 - Post Video on Youtube Channel
                    case 11:
                        System.out.print("Enter Channel Id to post video on: ");
                        String postChannelId = scanner.next();
                        YoutubeChannel postChannel = youtubeSystem.getYoutubeChannel(postChannelId);

                        if (postChannel == null) {
                            System.out.println("❌ Channel not found with Id: " + postChannelId);
                            break;
                        };

                        scanner.nextLine();

                        System.out.print("Enter Video Title: ");
                        String videoTitle = scanner.nextLine();

                        System.out.print("Enter Video Description: ");
                        String videoDescription = scanner.nextLine();

                        System.out.print("Enter Video Visibility (public/private, default = public): ");
                        String visibilityInput = scanner.next().trim().toLowerCase();
                        String visibility = visibilityInput.equals("private") ? "private" : "public";

                        System.out.println("\nPosting video...\n");
                        Video uploadedVideo = youtubeSystem.uploadVideoToChannel(postChannel, videoTitle, videoDescription, visibility);

                        System.out.println();
                        if (uploadedVideo != null) {
                            System.out.println("✅ Video posted successfully on channel '" + postChannel.getName() + "'!\n");
                            System.out.println(uploadedVideo);
                        } else {
                            System.out.println("❌ Failed to post video on channel.");
                        }

                        System.out.println();
                        break;

                    // ✅ Case 12 - List All Videos on a Channel
                    case 12:
                        System.out.print("Enter Channel Id to list videos: ");
                        String listChannelId = scanner.next();
                        YoutubeChannel listChannel = youtubeSystem.getYoutubeChannel(listChannelId);

                        if (listChannel == null) {
                            System.out.println("❌ Channel not found with Id: " + listChannelId);
                            break;
                        };

                        ArrayList<Video> channelVideos = listChannel.getVideos();
                        if (channelVideos.isEmpty()) {
                            System.out.println("📹 No videos found in this channel.");
                        } else {
                            System.out.println("📹 Videos in Channel '" + listChannel.getName() + "':\n");
                            for (Video video : channelVideos) {
                                System.out.println(video);
                                System.out.println();
                            }
                        }
                        break;

                    // ✅ Case 13 - List all Videos
                    case 13:
                        ArrayList<Video> allVideos = youtubeSystem.getAllVideos();
                        System.out.println();

                        if (allVideos.isEmpty()) {
                            System.out.println("📹 No videos found in the system.\n");
                        } else {
                            System.out.println("📹 Videos in the System:");
                            for (Video video : allVideos) {
                                System.out.println(video);
                                System.out.println();
                            }
                        }

                        System.out.println();
                        break;

                    // ✅ Case 14 - Edit User Notification Preference
                    case 14:
                        System.out.print("Enter User ID to edit notification preference: ");
                        String notifyUserId = scanner.next();
                        User notifyUser = youtubeSystem.getUser(notifyUserId);
                        if (notifyUser == null) {
                            System.out.println("❌ User not found with ID: " + notifyUserId);
                            break;
                        }

                        NotificationStratergy newNotificationPreference;
                        System.out.print("Choose new notification preference (email/sms/whatsapp/all): ");
                        String newPrefInput = scanner.next().trim().toLowerCase();

                        if (newPrefInput.equals("email")) {
                            newNotificationPreference = new EmailNotification();
                        } else if (newPrefInput.equals("sms")) {
                            newNotificationPreference = new SMSNotification();
                        } else if (newPrefInput.equals("whatsapp")) {
                            newNotificationPreference = new WhatsappNotification();
                        } else if (newPrefInput.equals("all")) {
                            newNotificationPreference = new AllNotification();
                        } else {
                            System.out.println("❌ Invalid input. Notification preference not changed.");
                            break;
                        }

                        notifyUser.setNotificationPreference(newNotificationPreference);
                        System.out.println("✅ Notification preference updated successfully!");
                        break;

                    // ✅ Case 15 - Exit
                    case 15:
                        System.out.println("👋 Exiting... Goodbye!");
                        scanner.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("⚠️ Invalid option. Please choose between 1-15.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a number.");
            }

        }
    }
}
