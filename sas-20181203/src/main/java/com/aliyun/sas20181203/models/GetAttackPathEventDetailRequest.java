// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAttackPathEventDetailRequest extends TeaModel {
    /**
     * <p>The event ID.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListAttackPathEvent~~">ListAttackPathEvent</a> operation to query the event ID.
     * Note: This parameter is actually required. If it is not provided, the API returns InvalidParam (HTTP 400) with the error message &quot;The parameter EventId should not be null&quot;.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("EventId")
    public Long eventId;

    /**
     * <p>The data source. Default value: <strong>default</strong>. Valid values:</p>
     * <ul>
     * <li><strong>caasm</strong>: Attack surface.</li>
     * <li><strong>default</strong>: Attack path.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("EventSource")
    public String eventSource;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetAttackPathEventDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAttackPathEventDetailRequest self = new GetAttackPathEventDetailRequest();
        return TeaModel.build(map, self);
    }

    public GetAttackPathEventDetailRequest setEventId(Long eventId) {
        this.eventId = eventId;
        return this;
    }
    public Long getEventId() {
        return this.eventId;
    }

    public GetAttackPathEventDetailRequest setEventSource(String eventSource) {
        this.eventSource = eventSource;
        return this;
    }
    public String getEventSource() {
        return this.eventSource;
    }

    public GetAttackPathEventDetailRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetAttackPathEventDetailRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
