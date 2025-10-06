package dream.julian.exampleproject.events.own;

import dream.julian.exampleproject.data.PlayerData;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PlayerCreationEvent extends OwnEvent {
    private PlayerData data;

    public PlayerCreationEvent(PlayerData data) {
        super();
        this.data = data;
    }
}
