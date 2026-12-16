// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListReportDefinitionsRequest extends TeaModel {
    /**
     * <p>The ID of the primary sales site. If this parameter is left empty, the ID of the sales site to which the current user belongs is used by default.</p>
     * 
     * <strong>example:</strong>
     * <p>2684201000001</p>
     */
    @NameInMap("Nbid")
    public String nbid;

    public static ListReportDefinitionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListReportDefinitionsRequest self = new ListReportDefinitionsRequest();
        return TeaModel.build(map, self);
    }

    public ListReportDefinitionsRequest setNbid(String nbid) {
        this.nbid = nbid;
        return this;
    }
    public String getNbid() {
        return this.nbid;
    }

}
