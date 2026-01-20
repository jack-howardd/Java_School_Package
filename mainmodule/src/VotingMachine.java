public class VotingMachine {
    private String issue;
    private int numberYesVotes;
    private int numberNoVotes;

    public VotingMachine(String issue) {
        this.issue = issue;
        this.numberYesVotes = 0;
        this.numberNoVotes = 0;
    }

    public void voteYes() {
        numberYesVotes++;
    }

    public void voteNo() {
        numberNoVotes++;
    }

    public int returnYesCount() {
        return numberYesVotes;
    }

    public int returnNoCount() {
        return numberNoVotes;
    }

    public void clearMachine() {
        this.numberYesVotes = 0;
        this.numberNoVotes = 0;
    }

    public String toString() {
        return "Issue: " + issue + ", Yes: " + returnYesCount() + ", No: " + returnNoCount();
    }

    public static void main(String[] args) {
        VotingMachine vm = new VotingMachine("stuff");
        vm.voteYes();
        System.out.println(vm.toString());
    }
}