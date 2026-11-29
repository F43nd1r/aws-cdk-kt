package com.faendir.awscdkkt.generated.interfaces.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.ecs.TaskSetReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTaskSetReference(initializer: @AwsCdkDsl TaskSetReference.Builder.() -> Unit = {}): TaskSetReference = TaskSetReference.Builder().apply(initializer).build()
