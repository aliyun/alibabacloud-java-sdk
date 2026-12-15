// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class PutAnnotationDataRequest extends TeaModel {
    /**
     * <p>The unique identifier of the data.</p>
     * 
     * <strong>example:</strong>
     * <p>2156d560fc7c01420542df92cd6365ds</p>
     */
    @NameInMap("annotationdataId")
    public String annotationdataId;

    /**
     * <p>The data struct.</p>
     */
    @NameInMap("mlDataParam")
    public MLDataParam mlDataParam;

    /**
     * <p>The raw log data.</p>
     * 
     * <strong>example:</strong>
     * <p>[
     *         {
     *             &quot;time&quot;: &quot;1694761550&quot;,
     *             &quot;cnt&quot;: &quot;45416&quot;,
     *             &quot;cnt2&quot;: &quot;12454&quot;
     *         }
     * ]</p>
     */
    @NameInMap("rawLog")
    public java.util.List<java.util.Map<String, String>> rawLog;

    public static PutAnnotationDataRequest build(java.util.Map<String, ?> map) throws Exception {
        PutAnnotationDataRequest self = new PutAnnotationDataRequest();
        return TeaModel.build(map, self);
    }

    public PutAnnotationDataRequest setAnnotationdataId(String annotationdataId) {
        this.annotationdataId = annotationdataId;
        return this;
    }
    public String getAnnotationdataId() {
        return this.annotationdataId;
    }

    public PutAnnotationDataRequest setMlDataParam(MLDataParam mlDataParam) {
        this.mlDataParam = mlDataParam;
        return this;
    }
    public MLDataParam getMlDataParam() {
        return this.mlDataParam;
    }

    public PutAnnotationDataRequest setRawLog(java.util.List<java.util.Map<String, String>> rawLog) {
        this.rawLog = rawLog;
        return this;
    }
    public java.util.List<java.util.Map<String, String>> getRawLog() {
        return this.rawLog;
    }

}
