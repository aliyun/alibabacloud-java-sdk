// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class CreateDataSetRecordRequest extends TeaModel {
    /**
     * <p>The optional request token. The operation checks for duplicate records based on the primary key of the dataset.</p>
     * 
     * <strong>example:</strong>
     * <p>tf-t0-3-create-record</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The ID of the dataset to which the record is written.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dataset-demo</p>
     */
    @NameInMap("DataSetId")
    public String dataSetId;

    /**
     * <p>The JSON object string, which must contain the primary key field of the dataset and its value.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;key&quot;:&quot;tf-t0-3-record&quot;,&quot;value&quot;:&quot;demo&quot;}</p>
     */
    @NameInMap("DataSetRecordValues")
    public String dataSetRecordValues;

    /**
     * <p>The language type. Valid values: zh (Chinese) and en (English).</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static CreateDataSetRecordRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDataSetRecordRequest self = new CreateDataSetRecordRequest();
        return TeaModel.build(map, self);
    }

    public CreateDataSetRecordRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateDataSetRecordRequest setDataSetId(String dataSetId) {
        this.dataSetId = dataSetId;
        return this;
    }
    public String getDataSetId() {
        return this.dataSetId;
    }

    public CreateDataSetRecordRequest setDataSetRecordValues(String dataSetRecordValues) {
        this.dataSetRecordValues = dataSetRecordValues;
        return this;
    }
    public String getDataSetRecordValues() {
        return this.dataSetRecordValues;
    }

    public CreateDataSetRecordRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
