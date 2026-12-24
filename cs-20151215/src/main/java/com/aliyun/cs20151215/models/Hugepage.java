// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class Hugepage extends TeaModel {
    /**
     * <p>The amount of time that khugepaged waits before retrying after failing to allocate a large page. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>120000</p>
     */
    @NameInMap("khugepagedAllocSleepMillisecs")
    public Long khugepagedAllocSleepMillisecs;

    /**
     * <p>Specifies whether khugepaged is allowed to defragment memory when attempting to merge large pages. 0 indicates disabled, and 1 indicates enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("khugepagedDefrag")
    public Long khugepagedDefrag;

    /**
     * <p>The number of memory pages that khugepaged scans in each cycle. Unit: pages.</p>
     * 
     * <strong>example:</strong>
     * <p>4096</p>
     */
    @NameInMap("khugepagedPagesToScan")
    public Long khugepagedPagesToScan;

    /**
     * <p>The wait time between two scan cycles of khugepaged. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("khugepagedScanSleepMillisecs")
    public Long khugepagedScanSleepMillisecs;

    /**
     * <p>The memory defragmentation policy used when allocating transparent huge pages. For example, <code>madvise</code> indicates that synchronous defragmentation is performed only on memory regions marked by applications with <code>MADV_HUGEPAGE</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>madvise</p>
     */
    @NameInMap("transparentDefrag")
    public String transparentDefrag;

    /**
     * <p>The enablement mode for transparent huge pages. For example, <code>always</code> indicates that transparent huge pages are enabled system-wide.</p>
     * 
     * <strong>example:</strong>
     * <p>always</p>
     */
    @NameInMap("transparentEnabled")
    public String transparentEnabled;

    public static Hugepage build(java.util.Map<String, ?> map) throws Exception {
        Hugepage self = new Hugepage();
        return TeaModel.build(map, self);
    }

    public Hugepage setKhugepagedAllocSleepMillisecs(Long khugepagedAllocSleepMillisecs) {
        this.khugepagedAllocSleepMillisecs = khugepagedAllocSleepMillisecs;
        return this;
    }
    public Long getKhugepagedAllocSleepMillisecs() {
        return this.khugepagedAllocSleepMillisecs;
    }

    public Hugepage setKhugepagedDefrag(Long khugepagedDefrag) {
        this.khugepagedDefrag = khugepagedDefrag;
        return this;
    }
    public Long getKhugepagedDefrag() {
        return this.khugepagedDefrag;
    }

    public Hugepage setKhugepagedPagesToScan(Long khugepagedPagesToScan) {
        this.khugepagedPagesToScan = khugepagedPagesToScan;
        return this;
    }
    public Long getKhugepagedPagesToScan() {
        return this.khugepagedPagesToScan;
    }

    public Hugepage setKhugepagedScanSleepMillisecs(Long khugepagedScanSleepMillisecs) {
        this.khugepagedScanSleepMillisecs = khugepagedScanSleepMillisecs;
        return this;
    }
    public Long getKhugepagedScanSleepMillisecs() {
        return this.khugepagedScanSleepMillisecs;
    }

    public Hugepage setTransparentDefrag(String transparentDefrag) {
        this.transparentDefrag = transparentDefrag;
        return this;
    }
    public String getTransparentDefrag() {
        return this.transparentDefrag;
    }

    public Hugepage setTransparentEnabled(String transparentEnabled) {
        this.transparentEnabled = transparentEnabled;
        return this;
    }
    public String getTransparentEnabled() {
        return this.transparentEnabled;
    }

}
