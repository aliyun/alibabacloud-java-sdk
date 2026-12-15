// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class SubmitImageGenerationTaskForPartnerRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>partner-image-request-0001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;prompt&quot;:&quot;A bright cafe interior with wooden tables&quot;,&quot;size&quot;:&quot;2048*1536&quot;}]</p>
     */
    @NameInMap("Items")
    public String items;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Measure")
    public Boolean measure;

    /**
     * <strong>example:</strong>
     * <p>site-example</p>
     */
    @NameInMap("SiteId")
    public String siteId;

    public static SubmitImageGenerationTaskForPartnerRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitImageGenerationTaskForPartnerRequest self = new SubmitImageGenerationTaskForPartnerRequest();
        return TeaModel.build(map, self);
    }

    public SubmitImageGenerationTaskForPartnerRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SubmitImageGenerationTaskForPartnerRequest setItems(String items) {
        this.items = items;
        return this;
    }
    public String getItems() {
        return this.items;
    }

    public SubmitImageGenerationTaskForPartnerRequest setMeasure(Boolean measure) {
        this.measure = measure;
        return this;
    }
    public Boolean getMeasure() {
        return this.measure;
    }

    public SubmitImageGenerationTaskForPartnerRequest setSiteId(String siteId) {
        this.siteId = siteId;
        return this;
    }
    public String getSiteId() {
        return this.siteId;
    }

}
