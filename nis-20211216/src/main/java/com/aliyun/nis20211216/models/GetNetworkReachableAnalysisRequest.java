// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class GetNetworkReachableAnalysisRequest extends TeaModel {
    /**
     * <p>The ID of the network reachability analysis task. You can obtain the network reachability analysis ID by calling the <strong>CreateNetworkRearchableAnalysis</strong> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>nra-90eef36a9e6e4662****</p>
     */
    @NameInMap("NetworkReachableAnalysisId")
    public String networkReachableAnalysisId;

    /**
     * <p>The region ID of the network reachability analysis task.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static GetNetworkReachableAnalysisRequest build(java.util.Map<String, ?> map) throws Exception {
        GetNetworkReachableAnalysisRequest self = new GetNetworkReachableAnalysisRequest();
        return TeaModel.build(map, self);
    }

    public GetNetworkReachableAnalysisRequest setNetworkReachableAnalysisId(String networkReachableAnalysisId) {
        this.networkReachableAnalysisId = networkReachableAnalysisId;
        return this;
    }
    public String getNetworkReachableAnalysisId() {
        return this.networkReachableAnalysisId;
    }

    public GetNetworkReachableAnalysisRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
