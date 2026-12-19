import java.util.List;

public class QuestSnapshot {
    private final int questId;
    private final int characterId;
    private final List<QuestItemSnapshot>  questItemSnapshot;
    private final String status;

    public QuestSnapshot(int questId, Character character) {
        this.questId = questId;
        if (character == null) {
            throw new IllegalArgumentException("Персонаж не может быть null");
        }
        else{
            this.characterId = character.getId();
        }
        this.questItemSnapshot = character.createInventorySnapshot();
        this.status = "ACTIVE";
    }

    public int getQuestId() {
        return questId;
    }
    public int getCharacterId() {
        return characterId;
    }
    public String getStatus() {
        return status;
    }
    public int getItemsCount() {
        return questItemSnapshot.size() ;
    }

    public void printSnapshot() {
        System.out.println("=== Снимок квеста №" + questId + " ===");
        System.out.println("Персонаж ID: " + characterId);
        System.out.println("Статус: " + status);
        System.out.println("Предметы:");
        for (QuestItemSnapshot s : questItemSnapshot) {
            System.out.println("  " + s);
        }
    }

}