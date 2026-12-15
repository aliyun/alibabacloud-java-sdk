// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue extends TeaModel {
    /**
     * <p>The number of active findings with external access for the resource type.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TotalActiveCrossAccount")
    public Long totalActiveCrossAccount;

    /**
     * <p>The number of active findings with public access for the resource type.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("TotalActivePublic")
    public Long totalActivePublic;

    public static FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue build(java.util.Map<String, ?> map) throws Exception {
        FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue self = new FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue();
        return TeaModel.build(map, self);
    }

    public FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue setTotalActiveCrossAccount(Long totalActiveCrossAccount) {
        this.totalActiveCrossAccount = totalActiveCrossAccount;
        return this;
    }
    public Long getTotalActiveCrossAccount() {
        return this.totalActiveCrossAccount;
    }

    public FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue setTotalActivePublic(Long totalActivePublic) {
        this.totalActivePublic = totalActivePublic;
        return this;
    }
    public Long getTotalActivePublic() {
        return this.totalActivePublic;
    }

}
