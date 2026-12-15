// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ResolveModelAmbiguity extends TeaModel {
    /**
     * <p>The list of candidate options. The structure is <strong>determined by the type field</strong>. Both structures include an id field (such as o1 or o2) for the caller to return the selection. When type is semantic, each item contains exactly four fields: id, label, description, and context. The context field is isomorphic to the top-level context in the response (<strong>note that the candidate option itself is not the context, but a wrapper around it</strong>). When type is data_source, each item contains exactly two fields: id and dataSource. The physical coordinates are embedded in the dataSource field (including region, project, and logstore) and <strong>are not placed directly at the top level of the candidate option</strong>. Each item is an <strong>open object</strong>. The server may add or remove fields as the semantic layer evolves. Read the fields as needed and tolerate unknown fields.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;id&quot;: &quot;o1&quot;, &quot;dataSource&quot;: {&quot;region&quot;: &quot;cn-hangzhou&quot;, &quot;project&quot;: &quot;order-logs-a&quot;, &quot;logstore&quot;: &quot;orders&quot;}}, {&quot;id&quot;: &quot;o2&quot;, &quot;dataSource&quot;: {&quot;region&quot;: &quot;cn-hangzhou&quot;, &quot;project&quot;: &quot;order-logs-b&quot;, &quot;logstore&quot;: &quot;orders&quot;}}]</p>
     */
    @NameInMap("options")
    public java.util.List<java.util.Map<String, ?>> options;

    /**
     * <p>The clarification question for the caller. You can display this question directly to users or downstream agents to make a selection from the options.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Select the data source to use for this query</p>
     */
    @NameInMap("question")
    public String question;

    /**
     * <p>The ambiguity type. Valid values: semantic (the question semantically points to multiple candidate contexts) and data_source (the semantics are unique, but correspond to multiple physical data source coordinates). Note that the data_source value of this field is different from the dataSource field at the top level of the response.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>data_source</p>
     */
    @NameInMap("type")
    public String type;

    public static ResolveModelAmbiguity build(java.util.Map<String, ?> map) throws Exception {
        ResolveModelAmbiguity self = new ResolveModelAmbiguity();
        return TeaModel.build(map, self);
    }

    public ResolveModelAmbiguity setOptions(java.util.List<java.util.Map<String, ?>> options) {
        this.options = options;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getOptions() {
        return this.options;
    }

    public ResolveModelAmbiguity setQuestion(String question) {
        this.question = question;
        return this;
    }
    public String getQuestion() {
        return this.question;
    }

    public ResolveModelAmbiguity setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
