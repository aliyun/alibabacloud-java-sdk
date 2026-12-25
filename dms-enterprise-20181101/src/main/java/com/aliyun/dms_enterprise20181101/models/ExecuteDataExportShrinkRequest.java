// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ExecuteDataExportShrinkRequest extends TeaModel {
    /**
     * <p>The execution parameters:</p>
     * <pre><code class="language-json">{
     *   &quot;mode&quot; : &quot;FAST&quot;,  // The data export mode. Default value: FAST. NORMAL allows interruptions.
     *   &quot;encoding&quot; : &quot;UTF8&quot;,  // The encoding format.
     *   &quot;startTime&quot; : &quot;2022-12-22 00:00:00&quot;,  // The start time of the export.
     *   &quot;transaction&quot; : false,    // Specifies whether to enable transactions.
     *   &quot;fileType&quot; : &quot;SQL&quot;    // The export format.
     * }
     * </code></pre>
     * <blockquote>
     * <p>In addition to the values shown in the preceding example, mode, encoding, and fileType also support the following values:</p>
     * <ul>
     * <li>mode: NORMAL.</li>
     * <li>encoding: UTF8MB4, GB2312, ISO_8859_1, GBK, LATAIN1, and CP1252.</li>
     * <li>fileType: XLSX, CSV, JSON, and TXT.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{    &quot;fileType&quot;: &quot;CSV&quot;,    &quot;encoding&quot;: &quot;&quot;  }</p>
     */
    @NameInMap("ActionDetail")
    public String actionDetailShrink;

    /**
     * <p>The ticket ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("OrderId")
    public Long orderId;

    /**
     * <p>The Alibaba Cloud account UID of the user who actually calls the API. &lt;props=&quot;china&quot;&gt;For more information, see <a href="https://help.aliyun.com/document_detail/2835451.html">Specify the API caller</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>21400447956867****</p>
     */
    @NameInMap("RealLoginUserUid")
    public String realLoginUserUid;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>To obtain the tenant ID, move the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>-1</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static ExecuteDataExportShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ExecuteDataExportShrinkRequest self = new ExecuteDataExportShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ExecuteDataExportShrinkRequest setActionDetailShrink(String actionDetailShrink) {
        this.actionDetailShrink = actionDetailShrink;
        return this;
    }
    public String getActionDetailShrink() {
        return this.actionDetailShrink;
    }

    public ExecuteDataExportShrinkRequest setOrderId(Long orderId) {
        this.orderId = orderId;
        return this;
    }
    public Long getOrderId() {
        return this.orderId;
    }

    public ExecuteDataExportShrinkRequest setRealLoginUserUid(String realLoginUserUid) {
        this.realLoginUserUid = realLoginUserUid;
        return this;
    }
    public String getRealLoginUserUid() {
        return this.realLoginUserUid;
    }

    public ExecuteDataExportShrinkRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
