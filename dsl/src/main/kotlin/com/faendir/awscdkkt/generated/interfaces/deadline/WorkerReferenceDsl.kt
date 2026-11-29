package com.faendir.awscdkkt.generated.interfaces.deadline

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.deadline.WorkerReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildWorkerReference(initializer: @AwsCdkDsl WorkerReference.Builder.() -> Unit = {}): WorkerReference = WorkerReference.Builder().apply(initializer).build()
