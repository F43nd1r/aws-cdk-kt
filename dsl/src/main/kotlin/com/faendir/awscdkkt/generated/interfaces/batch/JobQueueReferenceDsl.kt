package com.faendir.awscdkkt.generated.interfaces.batch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.batch.JobQueueReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildJobQueueReference(initializer: @AwsCdkDsl JobQueueReference.Builder.() -> Unit = {}): JobQueueReference = JobQueueReference.Builder().apply(initializer).build()
