/**
 * Actor
 */
public class Actor {

    private String actorId;
    private String actorName;
    private ActorRole actorRole;

    public Actor(String actorId, String actorName, ActorRole actorRole) {
        this.actorId = actorId;
        this.actorName = actorName;
        this.actorRole = actorRole;
    }

    public String getActorId() {
        return actorId;
    }

    public String getActorName() {
        return actorName;
    }

    public ActorRole getActorRole() {
        return actorRole;
    }
}