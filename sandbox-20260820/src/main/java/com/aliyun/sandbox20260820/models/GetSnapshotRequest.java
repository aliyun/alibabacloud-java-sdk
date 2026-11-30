// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sandbox20260820.models;

import com.aliyun.tea.*;

public class GetSnapshotRequest extends TeaModel {
    /**
     * <p>The ID of the team to which the snapshot belongs. This parameter is required. If this parameter is not specified, the API returns a 400 error.</p>
     * 
     * <strong>example:</strong>
     * <p>team-0123456789abcdef</p>
     */
    @NameInMap("teamID")
    public String teamID;

    public static GetSnapshotRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSnapshotRequest self = new GetSnapshotRequest();
        return TeaModel.build(map, self);
    }

    public GetSnapshotRequest setTeamID(String teamID) {
        this.teamID = teamID;
        return this;
    }
    public String getTeamID() {
        return this.teamID;
    }

}
