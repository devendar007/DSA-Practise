class User{
    int userId;
    Set<User> followers=new HashSet<>();
    Set<User> following=new HashSet<>();
    Set<Tweet> tweets=new HashSet<>();
    User(int userId){
        this.userId=userId;
    }
}
class Tweet{
    int tweetId;
    int time;
    Tweet(int tweetId,int time){
    this.tweetId=tweetId;
    this.time=time;
}
}
class Twitter {
   Map<Integer,User> userMap;
   int t;
    public Twitter() {
        userMap=new HashMap<>();
        t=0;
    }
    
    public void postTweet(int userId, int tweetId) {
        if(!userMap.containsKey(userId)){
            userMap.put(userId,new User(userId));
        
        }
       User user=userMap.get(userId);
       user.tweets.add(new Tweet(tweetId,t));
       t++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        //to-do
        PriorityQueue<Tweet> pq=new PriorityQueue<>((a,b)->Integer.compare(b.time,a.time));
        //adding user post
            List<Integer> posts=new ArrayList<>();
        
        User user=userMap.get(userId);
            if(user==null) return posts;
           
           
        for(Tweet t:user.tweets) pq.add(t);

        for(User u:user.following){
            for(Tweet t:u.tweets){
                pq.add(t);
            }
        }
    
        int i=0;
        while(pq.size()!=0&&i<10){
            Tweet t=pq.poll();
            posts.add(t.tweetId);
            i++;
        }
        return posts;
    }
    
    public void follow(int followerId, int followeeId) {
        if(!userMap.containsKey(followerId)){
            userMap.put(followerId,new User(followerId));
        
        }
         if(!userMap.containsKey(followeeId)){
            userMap.put(followeeId,new User(followeeId));
        
        }

      User follower=userMap.get(followerId);
      User followee=userMap.get(followeeId);
       followee.followers.add(follower);
       follower.following.add(followee);



    }
    
    public void unfollow(int followerId, int followeeId) {
         User follower=userMap.get(followerId);
      User followee=userMap.get(followeeId);
      
       followee.followers.remove(follower);
       follower.following.remove(followee);


    }
}
