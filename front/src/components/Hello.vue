<script setup>

import {ref} from 'vue'

    const message = ref("MyClass");
    
    defineExpose({
        message
    });

</script>

<template>
<H1 class = MyClass> "Hello" component with class named "{{ message }}"" </H1>
<H1 :class = message> "Hello" component with class named "{{ message }}"" </H1>
</template>

<style>
.MyClass {
  font-family: 'Courier New', Courier, monospace;
  color: red;
}
</style>