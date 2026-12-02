// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class WriteEntityPortraitRequest extends TeaModel {
    /**
     * <p>The inspection raw text or architecture description.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>The node pool uses pay-as-you-go elastic nodes</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>The cognitive dimension identifier. Valid values: user_input, infrastructure, compute, workload, delivery, dependency, security, resilience, and observability.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>infrastructure</p>
     */
    @NameInMap("dimension")
    public String dimension;

    /**
     * <p>The stable name of the architecture document within the dimension. This parameter is required for arch and a 422 error is returned if it is missing. This parameter is ignored when inspection is passed.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-plan</p>
     */
    @NameInMap("docSlug")
    public String docSlug;

    /**
     * <p>The material type. inspection indicates inspection raw text, and arch indicates architecture documents.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>inspection</p>
     */
    @NameInMap("kind")
    public String kind;

    /**
     * <p>The time when the inspection occurred, in UTC. This parameter is used only for inspection. If you do not specify this parameter, the current server time is used. This parameter is ignored when arch is passed.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T06:00:00Z</p>
     */
    @NameInMap("occurredAt")
    public String occurredAt;

    /**
     * <p>The source of the architecture document, such as gitops, wiki, or manual. This parameter is used only for arch. Default value: manual. This parameter is ignored when inspection is passed.</p>
     * 
     * <strong>example:</strong>
     * <p>manual</p>
     */
    @NameInMap("source")
    public String source;

    /**
     * <p>Reserved for compatibility. Architecture fact extraction is always completed before this call returns, and summary refresh starts immediately. This field no longer delays these two steps. Default value: false. When a 200 status code is returned, the summary is usually not yet complete.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("syncIngest")
    public Boolean syncIngest;

    /**
     * <p>The title of the architecture document. This parameter is used only for arch and is ignored when inspection is passed.</p>
     * 
     * <strong>example:</strong>
     * <p>Production cluster VPC planning</p>
     */
    @NameInMap("title")
    public String title;

    public static WriteEntityPortraitRequest build(java.util.Map<String, ?> map) throws Exception {
        WriteEntityPortraitRequest self = new WriteEntityPortraitRequest();
        return TeaModel.build(map, self);
    }

    public WriteEntityPortraitRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public WriteEntityPortraitRequest setDimension(String dimension) {
        this.dimension = dimension;
        return this;
    }
    public String getDimension() {
        return this.dimension;
    }

    public WriteEntityPortraitRequest setDocSlug(String docSlug) {
        this.docSlug = docSlug;
        return this;
    }
    public String getDocSlug() {
        return this.docSlug;
    }

    public WriteEntityPortraitRequest setKind(String kind) {
        this.kind = kind;
        return this;
    }
    public String getKind() {
        return this.kind;
    }

    public WriteEntityPortraitRequest setOccurredAt(String occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }
    public String getOccurredAt() {
        return this.occurredAt;
    }

    public WriteEntityPortraitRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public WriteEntityPortraitRequest setSyncIngest(Boolean syncIngest) {
        this.syncIngest = syncIngest;
        return this;
    }
    public Boolean getSyncIngest() {
        return this.syncIngest;
    }

    public WriteEntityPortraitRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
