package com.faendir.awscdkkt.generated.interfaces.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.glue.JobReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildJobReference(initializer: @AwsCdkDsl JobReference.Builder.() -> Unit = {}): JobReference = JobReference.Builder().apply(initializer).build()
