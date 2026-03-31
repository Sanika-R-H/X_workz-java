class UserAccountRunner {

    public static void main(String[] args) {
        UserAccount account = new UserAccount();
        account.setAccountId(221);
        account.setUsername("sanikarh");
        account.setEmail("sanikarhhuggi@gmail.com");
        account.setBio("Travelling");
        account.setFollowersCount(387);
        account.setFollowingCount(360);
        account.setIsPrivate(true);
        System.out.println("Account ID: " + account.getAccountId());
        System.out.println("Username: " + account.getUsername());
        System.out.println("Email: " + account.getEmail());
        System.out.println("Bio: " + account.getBio());
        System.out.println("Followers: " + account.getFollowersCount());
        System.out.println("Following: " + account.getFollowingCount());
        System.out.println("Is Private Account: " + account.getIsPrivate());
		
		UserAccount igacc1 = new UserAccount();
        igacc1.setAccountId(87317);
        igacc1.setUsername("sanikarh");
        igacc1.setEmail("sanikarhhuggi@gmail@gmail.com");
        igacc1.setBio("Travelling");
        igacc1.setFollowersCount(100000);
        igacc1.setFollowingCount(176);
        igacc1.setIsPrivate(false);
        System.out.println("Account ID: " + igacc1.getAccountId());
        System.out.println("Username: " + igacc1.getUsername());
        System.out.println("Email: " + igacc1.getEmail());
        System.out.println("Bio: " + igacc1.getBio());
        System.out.println("Followers: " + igacc1.getFollowersCount());
        System.out.println("Following: " + igacc1.getFollowingCount());
        System.out.println("Is Private Account: " + igacc1.getIsPrivate());
		
		UserAccount Xacc = new UserAccount();
        Xacc.setAccountId(845);
        Xacc.setUsername("sanikarh");
        Xacc.setEmail("sanikarhhuggi@gmail@email.com");
        Xacc.setBio("Travelling");
        Xacc.setFollowersCount(600);
        Xacc.setFollowingCount(870);
        Xacc.setIsPrivate(true);
        System.out.println("Account ID: " + Xacc.getAccountId());
        System.out.println("Username: " + Xacc.getUsername());
        System.out.println("Email: " + Xacc.getEmail());
        System.out.println("Bio: " + Xacc.getBio());
        System.out.println("Followers: " + Xacc.getFollowersCount());
        System.out.println("Following: " + Xacc.getFollowingCount());
        System.out.println("Is Private Account: " + Xacc.getIsPrivate());
		
		UserAccount FBacc = new UserAccount();
        FBacc.setAccountId(124);
        FBacc.setUsername("sanikarh");
        FBacc.setEmail("sanikarhhuggi@gmail.com");
        FBacc.setBio("Travelling");
        FBacc.setFollowersCount(5340);
        FBacc.setFollowingCount(50);
        FBacc.setIsPrivate(true);
        System.out.println("Account ID: " + FBacc.getAccountId());
        System.out.println("Username: " + FBacc.getUsername());
        System.out.println("Email: " + FBacc.getEmail());
        System.out.println("Bio: " + FBacc.getBio());
        System.out.println("Followers: " + FBacc.getFollowersCount());
        System.out.println("Following: " + FBacc.getFollowingCount());
        System.out.println("Is Private Account: " + FBacc.getIsPrivate());
		
		UserAccount Snap = new UserAccount();
        Snap.setAccountId(133);
        Snap.setUsername("sanikarh");
        Snap.setEmail("sanikarhhuggi@gmail.com");
        Snap.setBio("Travelling");
        Snap.setFollowersCount(650);
        Snap.setFollowingCount(446);
        Snap.setIsPrivate(true);
        System.out.println("Account ID: " + Snap.getAccountId());
        System.out.println("Username: " + Snap.getUsername());
        System.out.println("Email: " + Snap.getEmail());
        System.out.println("Bio: " + Snap.getBio());
        System.out.println("Followers: " + Snap.getFollowersCount());
        System.out.println("Following: " + Snap.getFollowingCount());
        System.out.println("Is Private Account: " + Snap.getIsPrivate());
    }
}