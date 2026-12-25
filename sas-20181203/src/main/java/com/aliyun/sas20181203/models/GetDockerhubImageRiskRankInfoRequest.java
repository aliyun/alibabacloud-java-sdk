// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetDockerhubImageRiskRankInfoRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The types of image dimensions for which to collect statistics.</p>
     * <blockquote>
     * <p>This parameter is required. You must specify at least one valid value. If no value is specified or all specified values are invalid, the API returns HTTP 400 and the error code -101.</p>
     * </blockquote>
     */
    @NameInMap("Types")
    public java.util.List<String> types;

    public static GetDockerhubImageRiskRankInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDockerhubImageRiskRankInfoRequest self = new GetDockerhubImageRiskRankInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetDockerhubImageRiskRankInfoRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetDockerhubImageRiskRankInfoRequest setTypes(java.util.List<String> types) {
        this.types = types;
        return this;
    }
    public java.util.List<String> getTypes() {
        return this.types;
    }

}
