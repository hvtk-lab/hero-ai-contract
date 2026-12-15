import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.session.ServerStatusDto
import io.github.hvtklab.heroai.contract.session.SessionSyncResponse

// Verify all feature packages resolve through the single published contract artifact.
data class Consumer(val session: SessionSyncResponse, val date: GameDate, val status: ServerStatusDto)
