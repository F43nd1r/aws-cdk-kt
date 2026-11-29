package com.faendir.awscdkkt.generated.interfaces.kafkaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.kafkaconnect.WorkerConfigurationReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildWorkerConfigurationReference(initializer: @AwsCdkDsl WorkerConfigurationReference.Builder.() -> Unit = {}): WorkerConfigurationReference = WorkerConfigurationReference.Builder().apply(initializer).build()
